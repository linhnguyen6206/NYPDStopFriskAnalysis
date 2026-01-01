/*
 * Copyright 2014, Michael T. Goodrich, Roberto Tamassia, Michael H. Goldwasser
 *
 * Developed for use with the book:
 *
 *    Data Structures and Algorithms in Java, Sixth Edition
 *    Michael T. Goodrich, Roberto Tamassia, and Michael H. Goldwasser
 *    John Wiley & Sons, 2014
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in
 *  the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
//package net.datastructures;

import java.util.ArrayList;
import java.util.Random;

/*
 * Map implementation using hash table with linear probing.
 *
 * @author Eric Zamore
 * @author Michael T. Goodrich
 * @author Roberto Tamassia
 * @author Michael H. Goldwasser
 */
public class DoubleHashMap<K,V> extends AbstractHashMap<K,V> {
  private MapEntry<K,V>[] table;        // a fixed array of entries (all initially null)
  private MapEntry<K,V> DEFUNCT = new MapEntry<>(null, null);   //sentinel

  private int n = 0;
  private long totalProbes = 0;
  private int maxProbes = 0;

  private int prime;
  private long scale;
  private long shift;

  // provide same constructors as base class
  /** Creates a hash table with capacity 17 and prime factor 109345121. */
  public DoubleHashMap() { super(); }

  /** Creates a hash table with given capacity and prime factor 109345121. */
  public DoubleHashMap(int cap) { 
    this(cap, 109345121);
  }

  /** Creates a hash table with the given capacity and prime factor. */
  public DoubleHashMap(int cap, int p) { 
    super(cap, p); 
    this.prime = p;
    Random rand = new Random();
    this.scale = rand.nextInt(prime - 1) + 1;
    this.shift = rand.nextInt(prime);
  }

  /** Creates an empty table having length equal to current capacity. */
  @Override
  @SuppressWarnings({"unchecked"})
  protected void createTable() {
    table = (MapEntry<K,V>[]) new MapEntry[capacity];   // safe cast
  }

  /** Returns true if location is either empty or the "defunct" sentinel. */
  private boolean isAvailable(int j) {
    return (table[j] == null || table[j] == DEFUNCT);
  }

  /**
   * 
   * hashValue method.
   * @param key K
   * @return integer
   */

  private int hashValue (K key) {
    return (int) ((Math.abs(key.hashCode() * scale + shift) % prime) % capacity);
  }
  /**
   * Searches for an entry with key equal to k (which is known to have
   * hash value h), returning the index at which it was found, or
   * returning -(a+1) where a is the index of the first empty or
   * available slot that can be used to store a new such entry.
   *
   * @param h the precalculated hash value of the given key
   * @param k the key
   * @return index of found entry or if not found, value -(a+1) where a is index of first available slot
   */
  private int findSlot(int h, K k) {
    int avail = -1;                               // no slot available (thus far)
    int j = h;                                    // index while scanning table
    int probes = 0;

    do {
      if (isAvailable(j)) {                       // may be either empty or defunct
        if (avail == -1) avail = j;               // this is the first available slot!
        if (table[j] == null) {
            totalProbes += probes;
            if (probes > maxProbes) {
              maxProbes = probes;
            }
            break;
        }              
      } else if (table[j].getKey().equals(k)) {
        return j;
      }
      probes++;
      j = (h + f(probes, k)) % capacity;                       // keep looking (cyclically)
    } while (probes < capacity && j != h);                             // stop if we return to the start
    return -(avail + 1);                          // search has failed
  }

  public int f (int i, K k) {
    int hash = Math.abs(k.hashCode());

    int q = capacity - 2;
    int step = q - (hash % q);


    if (step == 0) {
      step = 1;
    }
    return i * step;
  }

  public V put(K key, V value) {
    int h = hashValue(key);
    return bucketPut(h, key, value);
  }


  public V get(K key) {
    int h = hashValue(key);
    int j = findSlot(h, key);
    if (j < 0) return null;
    return table[j].getValue();
  }

  public boolean contains(K k) {
    return get(k) != null;
  }
  /**
   * Returns value associated with key k in bucket with hash value h.
   * If no such entry exists, returns null.
   * @param h  the hash value of the relevant bucket
   * @param k  the key of interest
   * @return   associate value (or null, if no such entry)
   */
  @Override
  protected V bucketGet(int h, K k) {
    int j = findSlot(h, k);
    if (j < 0) return null;                   // no match found
    return table[j].getValue();
  }

  /**
   * Associates key k with value v in bucket with hash value h, returning
   * the previously associated value, if any.
   * @param h  the hash value of the relevant bucket
   * @param k  the key of interest
   * @param v  the value to be associated
   * @return   previous value associated with k (or null, if no such entry)
   */
  @Override
  protected V bucketPut(int h, K k, V v) {
    int j = findSlot(h, k);
    if (j >= 0)                               // this key has an existing entry
      return table[j].setValue(v);
    table[-(j+1)] = new MapEntry<>(k, v);     // convert to proper index
    n++;
    return null;
  }

  /**
   * Removes entry having key k from bucket with hash value h, returning
   * the previously associated value, if found.
   * @param h  the hash value of the relevant bucket
   * @param k  the key of interest
   * @return   previous value associated with k (or null, if no such entry)
   */
  @Override
  protected V bucketRemove(int h, K k) {
    int j = findSlot(h, k);
    if (j < 0) return null;                   // nothing to remove
    V answer = table[j].getValue();
    table[j] = DEFUNCT;                       // mark this slot as deactivated
    n--;
    return answer;
  }

  /**
   * Returns an iterable collection of all key-value entries of the map.
   *
   * @return iterable collection of the map's entries
   */
  @Override
  public Iterable<Entry<K,V>> entrySet() {
    ArrayList<Entry<K,V>> buffer = new ArrayList<>();
    for (int h=0; h < capacity; h++)
      if (!isAvailable(h)) buffer.add(table[h]);
    return buffer;
  }

  public double getAvgProbes() {
    return (double) totalProbes / n;
  }

  public int getMaxProbes() {
    return maxProbes;
  }

  public double getLoadFactor() {
    return (double) n / capacity;
  }

  public double getAverage() {
    return (double) totalProbes / n;
  }
}
